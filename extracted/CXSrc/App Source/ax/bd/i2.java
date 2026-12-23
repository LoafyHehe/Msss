# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/i2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final synthetic b:Lax/bd/k2;


# direct methods
.method public synthetic constructor <init>(Lax/bd/k2;J)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/i2;->b:Lax/bd/k2;

    .line 5
    #@5
    .line 6
    const-string p1, "health_monitor"

    .line 7
    #@7
    .line 8
    invoke-static {p1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    #@c
    .line 13
    cmp-long p1, p2, v0

    .line 14
    #@e
    .line 15
    if-lez p1, :cond_0

    .line 16
    #@10
    .line 17
    const/4 p1, 0x1

    #@11
    .line 18
    goto :goto_0

    #@12
    .line 19
    :cond_0
    const/4 p1, 0x0

    #@13
    .line 20
    :goto_0
    invoke-static {p1}, Lax/ic/k;->a(Z)V

    .line 21
    .line 22
    #@16
    .line 23
    iput-wide p2, p0, Lax/bd/i2;->a:J

    .line 24
    #@18
    .line 25
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/i2;->b:Lax/bd/k2;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/f4;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    check-cast v1, Lax/bd/d3;

    .line 9
    #@9
    .line 10
    iget-object v1, v1, Lax/bd/d3;->t0:Lax/nc/c;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    #@e
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    #@11
    .line 18
    move-result-wide v1

    #@12
    .line 19
    invoke-virtual {v0}, Lax/bd/k2;->m()Landroid/content/SharedPreferences;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v0

    #@16
    .line 23
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v0

    #@1a
    .line 27
    const-string v3, "health_monitor:count"

    .line 28
    #@1c
    .line 29
    invoke-interface {v0, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 30
    .line 31
    #@1f
    .line 32
    const-string v3, "health_monitor:value"

    .line 33
    #@21
    .line 34
    invoke-interface {v0, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 35
    .line 36
    #@24
    .line 37
    const-string v3, "health_monitor:start"

    .line 38
    #@26
    .line 39
    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    #@29
    .line 42
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 43
    .line 44
    #@2c
    .line 45
    return-void
.end method
