# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 7 fields • 1 methods • 0 annotations • max 7 registers

.class public final Lax/bd/r4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/Boolean;

.field public final c:J

.field public final d:Lax/xc/r1;

.field public final e:Z

.field public final f:Ljava/lang/Long;

.field public final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lax/xc/r1;Ljava/lang/Long;)V
    .locals 3

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const/4 v0, 0x1

    #@4
    .line 5
    iput-boolean v0, p0, Lax/bd/r4;->e:Z

    .line 6
    #@6
    .line 7
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object p1

    #@d
    .line 14
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/bd/r4;->a:Landroid/content/Context;

    .line 18
    #@12
    .line 19
    iput-object p3, p0, Lax/bd/r4;->f:Ljava/lang/Long;

    .line 20
    #@14
    .line 21
    if-eqz p2, :cond_0

    .line 22
    #@16
    .line 23
    iput-object p2, p0, Lax/bd/r4;->d:Lax/xc/r1;

    .line 24
    #@18
    .line 25
    iget-boolean p1, p2, Lax/xc/r1;->Y:Z

    .line 26
    #@1a
    .line 27
    iput-boolean p1, p0, Lax/bd/r4;->e:Z

    .line 28
    #@1c
    .line 29
    iget-wide v1, p2, Lax/xc/r1;->X:J

    .line 30
    #@1e
    .line 31
    iput-wide v1, p0, Lax/bd/r4;->c:J

    .line 32
    #@20
    .line 33
    iget-object p1, p2, Lax/xc/r1;->n0:Ljava/lang/String;

    .line 34
    #@22
    .line 35
    iput-object p1, p0, Lax/bd/r4;->g:Ljava/lang/String;

    .line 36
    #@24
    .line 37
    iget-object p1, p2, Lax/xc/r1;->Z:Landroid/os/Bundle;

    .line 38
    #@26
    .line 39
    if-eqz p1, :cond_0

    .line 40
    #@28
    .line 41
    const-string p2, "dataCollectionDefaultEnabled"

    .line 42
    #@2a
    .line 43
    invoke-virtual {p1, p2, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 44
    .line 45
    #@2d
    .line 46
    move-result p1

    #@2e
    .line 47
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object p1

    #@32
    .line 51
    iput-object p1, p0, Lax/bd/r4;->b:Ljava/lang/Boolean;

    .line 52
    #@34
    .line 53
    :cond_0
    return-void
.end method
